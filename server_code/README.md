## 本项目完整源码是收费的  接毕业设计和论文

### 作者微信：grapro666 QQ：3642795578 (支持部署调试、支持代做毕设)

### 接javaweb、python、小程序、H5、APP、各种管理系统、单片机、嵌入式等开发

### 选题+开题报告+任务书+中期报告+程序定制+安装调试+论文+答辩ppt

**博客地址：
[https://blog.csdn.net/2303_76227485/article/details/162877081](https://blog.csdn.net/2303_76227485/article/details/162877081)**

**视频演示：
[https://www.bilibili.com/video/BV1jhNq6LEcM/](https://www.bilibili.com/video/BV1jhNq6LEcM/)**

**毕业设计所有选题地址：
[https://github.com/giteecode/allProject](https://github.com/giteecode/allProject)**

## 基于SpringBoot+Vue3校园商户意见反馈系统(源代码+数据库+17000字论文+ppt)
**项目编号：279**
## 一、系统介绍
本项目前后端分离，分为用户、商户、管理员3种角色。
### 1、用户：
注册登录、店铺反馈、反馈记录(待处理、已驳回、已处理)、在线联系商家、个人信息、密码修改、论坛交流、公告通知
### 2、商户：
- 商户注册登录、店铺信息管理、意见反馈管理(处理、驳回)、反馈处理(导出、通知、处理完成)、反馈统计(柱状图、饼状图、折线图)、热门问题词云图、在线联系用户、个人信息、密码修改
### 3、管理员：
- 首页数据可视化：用户人数、意见反馈总数、完成处理总数、反馈举报总数、反馈类型饼状图、热门问题词云图、月反馈量统计折线图、店铺反馈量统计柱状图、反馈处理量统计曲线图
- 菜单管理、轮播图管理、操作日志管理、信息通知管理、系统公告管理
- 用户管理、商家管理、店铺管理、意见反馈管理、反馈处理管理、反馈驳回管理、完成处理、反馈举报管理、帖子管理（审核、置顶）、帖子评论管理、分类管理
### 3、亮点：
- 后台首页大屏使用echarts图表统计，更直观的看出系统的运行数据。
- 使用aop切面和注解实现操作日志记录

## 二、所用技术
后端技术栈：
- Springboot
- MybatisPlus
- Mysql
- Maven

前端技术栈：
- Vue3
- Vue-router
- axios
- Element-Plus
- echarts

## 三、环境介绍
基础环境 :IDEA/eclipse, JDK17或以上, Mysql5.7及以上, Maven3.6, node18, navicat

所有项目以及源代码本人均调试运行无问题 可支持远程调试运行

## 四、页面截图
文档截图：
![contents](./picture/picture0.png)
### 1、用户：
![contents](./picture/picture1.png)
![contents](./picture/picture2.png)
![contents](./picture/picture3.png)
![contents](./picture/picture4.png)
![contents](./picture/picture5.png)
![contents](./picture/picture6.png)
![contents](./picture/picture7.png)
![contents](./picture/picture8.png)
![contents](./picture/picture9.png)
![contents](./picture/picture10.png)
![contents](./picture/picture11.png)
![contents](./picture/picture12.png)
![contents](./picture/picture13.png)
![contents](./picture/picture14.png)
![contents](./picture/picture15.png)
![contents](./picture/picture16.png)
![contents](./picture/picture17.png)
![contents](./picture/picture18.png)
![contents](./picture/picture19.png)
![contents](./picture/picture20.png)
![contents](./picture/picture21.png)
![contents](./picture/picture22.png)
![contents](./picture/picture23.png)
### 2、商户：
![contents](./picture/picture24.png)
![contents](./picture/picture25.png)
![contents](./picture/picture26.png)
![contents](./picture/picture27.png)
![contents](./picture/picture28.png)
![contents](./picture/picture29.png)
![contents](./picture/picture30.png)
![contents](./picture/picture31.png)
![contents](./picture/picture32.png)
![contents](./picture/picture33.png)
![contents](./picture/picture34.png)
![contents](./picture/picture35.png)
![contents](./picture/picture36.png)
![contents](./picture/picture37.png)
### 3、管理员：
![contents](./picture/picture38.png)
![contents](./picture/picture39.png)
![contents](./picture/picture40.png)
![contents](./picture/picture41.png)
![contents](./picture/picture42.png)
![contents](./picture/picture43.png)
![contents](./picture/picture44.png)
![contents](./picture/picture45.png)
![contents](./picture/picture46.png)
![contents](./picture/picture47.png)
![contents](./picture/picture48.png)
![contents](./picture/picture49.png)
![contents](./picture/picture50.png)
![contents](./picture/picture51.png)
![contents](./picture/picture52.png)
![contents](./picture/picture53.png)

## 五、浏览地址
前台地址：http://localhost:8082

- 用户账号密码：111/123456

后台地址：http://localhost:8081

- 商家账号密码：111/123456

- 管理员账号密码：admin/admin

## 六、部署教程
1. 使用Navicat或者其它工具，在mysql中创建对应名称的数据库，并执行项目的sql文件

2. 使用IDEA/Eclipse导入server_code项目，若为maven项目请选择maven，等待依赖下载完成

3. 修改application.yml里面的数据库配置，src/main/java/com/SpringbootSchemaApplication.java启动后端项目

4. vscode或idea打开client_code前台项目

5. 在编译器中打开terminal，执行npm install 依赖下载完成后执行 npm run serve,执行成功后会显示访问地址

6. vscode或idea打开manage_code后台项目

7. 在编译器中打开terminal，执行npm install 依赖下载完成后执行 npm run serve,执行成功后会显示访问地址
