package wingtravel.controller;

import cn.hutool.core.io.FileUtil;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import wingtravel.pojo.Result;
import wingtravel.service.UploadService;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

@RestController
@CrossOrigin
@RequestMapping("/files")
public class FileUploadController {

   //获取当前项目路径
   private static final String filePath = System.getProperty("user.dir")+"/files/";

    @PostMapping("/upload")
    public Result upload(MultipartFile file){  // 文件流  接收前端发送过来的文件
        //拿到文件名
        String originalFilename = file.getOriginalFilename();
        //判断目录是否存在
        if (FileUtil.isDirectory(filePath)){
            //如果目录不存在先创建目录
            FileUtil.mkdir(filePath);
        }
        //文件存储的完整路径
        //给文件名加一个唯一的标识
        String fileName = System.currentTimeMillis()+"_"+originalFilename;
        //完整的文件路径
        String realPath = filePath+fileName;
        try {
            FileUtil.writeBytes(file.getBytes(),realPath);
        } catch (IOException e) {
            return Result.error("文件上传失败");
        }
        //返回一个网络连接（http://localhost:8080/files/download/xxxx.jpg）
        String url = "http://localhost:8080/files/download/"+fileName;
        return Result.success(url);
    }

    @GetMapping("/download/{fileName}")
    public void  download(@PathVariable String fileName, HttpServletResponse response) throws IOException {
        String realPath = filePath + fileName;
        
        // 检查文件是否存在
        if (!FileUtil.exist(realPath)) {
            // 如果文件不存在，返回404
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            response.getWriter().write("File not found: " + fileName);
            return;
        }
        
        response.addHeader("Content-Disposition","attachment;filename="+ URLEncoder.encode(fileName, StandardCharsets.UTF_8));
        response.setContentType("application/octet-stream");
        OutputStream os = response.getOutputStream();
        //获取文件的字节数组
        byte[] bytes = FileUtil.readBytes(realPath);
        os.write(bytes);
        os.flush();
        os.close();
    }
}
