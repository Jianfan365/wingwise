package wingtravel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import wingtravel.pojo.Hotel;
import wingtravel.pojo.Result;
import wingtravel.pojo.Scene;
import wingtravel.pojo.Strategy;
import wingtravel.pojo.Ticket;
import wingtravel.service.UserHotelService;
import wingtravel.service.UserSceneService;
import wingtravel.service.UserStrategyService;
import wingtravel.service.UserTicketService;

import java.util.List;

@RestController
@RequestMapping("/recommend")
@Validated
@CrossOrigin
public class RecommendController {

    @Autowired
    private UserHotelService userHotelService;
    
    @Autowired
    private UserTicketService userTicketService;
    
    @Autowired
    private UserSceneService userSceneService;
    
    @Autowired
    private UserStrategyService userStrategyService;

    // 根据景点位置获取推荐酒店
    @GetMapping("/hotels")
    public Result<List<Hotel>> getHotelsByPlace(@RequestParam String place) {
        List<Hotel> hotels = userHotelService.getHotelsByPlace(place);
        return Result.success(hotels);
    }

    // 根据景点ID获取推荐门票
    @GetMapping("/tickets")
    public Result<List<Ticket>> getTicketsBySceneId(@RequestParam Integer sceneId) {
        List<Ticket> tickets = userTicketService.getTicketsBySceneId(sceneId);
        return Result.success(tickets);
    }
    
    // 根据酒店位置获取推荐景点
    @GetMapping("/scenes")
    public Result<List<Scene>> getScenesByPlace(@RequestParam String place) {
        List<Scene> scenes = userSceneService.getScenesByPlace(place);
        return Result.success(scenes);
    }
    
    // 根据地点获取推荐攻略
    @GetMapping("/strategies")
    public Result<List<Strategy>> getStrategiesByPlace(@RequestParam String place) {
        List<Strategy> strategies = userStrategyService.getStrategiesByPlace(place);
        return Result.success(strategies);
    }
    
    // 获取热度前三的景点
    @GetMapping("/top3HotScenes")
    public Result<List<Scene>> getTop3HotScenes() {
        List<Scene> scenes = userSceneService.getTop3HotScenes();
        return Result.success(scenes);
    }
}