import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import java.net.InetSocketAddress;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.io.*;
import java.util.*;

public class Main {
 static String escape(String s){return "\""+s.replace("\\","\\\\").replace("\"","\\\"").replace("\n","\\n").replace("\r","\\r")+"\"";}
 static String baseJson() throws IOException {
   Map<String,List<String>> grouped=new LinkedHashMap<>();
   List<String> lines=Files.readAllLines(Path.of("banco_embutido.csv"),StandardCharsets.UTF_8);
   for(int i=1;i<lines.size();i++){
     String[] v=lines.get(i).split(";",-1);
     if(v.length<6 || v[0].isBlank())continue;
     String row="["+escape(v[1])+","+escape(v[2])+","+escape(v[3])+","+escape(v[4])+","+escape(v[5])+"]";
     grouped.computeIfAbsent(v[0].trim().toUpperCase(Locale.ROOT),k->new ArrayList<>()).add(row);
   }
   List<String> pairs=new ArrayList<>();
   for(var e:grouped.entrySet())pairs.add(escape(e.getKey())+":"+"["+String.join(",",e.getValue())+"]");
   return "{"+String.join(",",pairs)+"}";
 }
 static void respond(HttpExchange x,int status,byte[] data,String type)throws IOException{
   x.getResponseHeaders().set("Content-Type",type+"; charset=utf-8");
   x.getResponseHeaders().set("X-Content-Type-Options","nosniff");
   x.sendResponseHeaders(status,data.length);
   try(OutputStream o=x.getResponseBody()){o.write(data);}
 }
 public static void main(String[] args)throws Exception{
   int port=Integer.parseInt(System.getenv().getOrDefault("PORT","8080"));
   HttpServer server=HttpServer.create(new InetSocketAddress("0.0.0.0",port),0);
   server.createContext("/",x->{
     try{
       String path=x.getRequestURI().getPath();
       if(!x.getRequestMethod().equals("GET")){respond(x,405,"Método não permitido".getBytes(StandardCharsets.UTF_8),"text/plain");return;}
       if(path.equals("/health")){respond(x,200,"ok".getBytes(StandardCharsets.UTF_8),"text/plain");return;}
       if(path.equals("/banco_embutido.csv")){respond(x,200,Files.readAllBytes(Path.of("banco_embutido.csv")),"text/csv");return;}
       if(path.equals("/" )||path.equals("/index.html")){
         String html=Files.readString(Path.of("index.html"),StandardCharsets.UTF_8).replace("__BASE_JSON__",baseJson());
         respond(x,200,html.getBytes(StandardCharsets.UTF_8),"text/html");return;
       }
       respond(x,404,"Não encontrado".getBytes(StandardCharsets.UTF_8),"text/plain");
     }catch(Exception e){e.printStackTrace();respond(x,500,"Erro interno".getBytes(StandardCharsets.UTF_8),"text/plain");}
   });
   server.start();System.out.println("Sabonaria Aurora DEMO na porta "+port);
 }
}
