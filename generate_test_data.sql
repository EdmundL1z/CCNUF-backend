-- CCNUF 测试数据生成脚本
-- 运行前确保MySQL服务已启动，数据库已创建

USE ccnuf;

-- 清空现有数据（按外键顺序）
SET FOREIGN_KEY_CHECKS = 0;
TRUNCATE TABLE likes;
TRUNCATE TABLE comments;
TRUNCATE TABLE posts;
TRUNCATE TABLE users;
SET FOREIGN_KEY_CHECKS = 1;

-- 插入测试用户（学号从000001开始，密码都是123456）
INSERT INTO users (id, username, password, nickname, student_id, avatar, bio, create_time) VALUES 
(1, '000001', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '小明', '000001', NULL, '这是用户小明的简介', NOW()),
(2, '000002', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '小红', '000002', NULL, '这是用户小红的简介', NOW()),
(3, '000003', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '学霸君', '000003', NULL, '这是用户学霸君的简介', NOW()),
(4, '000004', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '运动健将', '000004', NULL, '这是用户运动健将的简介', NOW()),
(5, '000005', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '程序猿', '000005', NULL, '这是用户程序猿的简介', NOW()),
(6, '000006', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '文艺青年', '000006', NULL, '这是用户文艺青年的简介', NOW()),
(7, '000007', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '摄影爱好者', '000007', NULL, '这是用户摄影爱好者的简介', NOW()),
(8, '000008', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '美食家', '000008', NULL, '这是用户美食家的简介', NOW()),
(9, '000009', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '旅行达人', '000009', NULL, '这是用户旅行达人的简介', NOW()),
(10, '000010', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '音乐控', '000010', NULL, '这是用户音乐控的简介', NOW());

-- 插入测试帖子
INSERT INTO posts (id, title, content, user_id, username, nickname, category, images, likes, comments, create_time, update_time) VALUES 
(1, '期末考试复习资料分享', '大家好，这里有整理好的复习资料，需要的同学可以自取。涵盖高数、线代、概率论等科目。', 1, '000001', '小明', '学习', NULL, 25, 8, NOW() - INTERVAL 1 DAY, NOW() - INTERVAL 1 DAY),
(2, '校园二手交易市场开通啦', '本人有一些闲置物品想要出售，价格实惠，欢迎咨询。', 2, '000002', '小红', '交易', NULL, 18, 5, NOW() - INTERVAL 2 DAY, NOW() - INTERVAL 2 DAY),
(3, '新生见面会活动回顾', '昨天的新生见面会非常成功，感谢大家的参与！', 3, '000003', '学霸君', '活动', NULL, 42, 12, NOW() - INTERVAL 3 DAY, NOW() - INTERVAL 3 DAY),
(4, '图书馆座位预约系统上线', '图书馆新推出了座位预约功能，大家可以提前预约座位了。', 4, '000004', '运动健将', '学习', NULL, 56, 15, NOW() - INTERVAL 4 DAY, NOW() - INTERVAL 4 DAY),
(5, '校园美食推荐', '校园里有几家不错的餐厅，推荐给大家尝试。', 5, '000005', '程序猿', '生活', NULL, 33, 9, NOW() - INTERVAL 5 DAY, NOW() - INTERVAL 5 DAY),
(6, '运动会精彩瞬间', '运动会的照片已经上传到网盘了，大家可以自行下载。', 6, '000006', '文艺青年', '活动', NULL, 28, 7, NOW() - INTERVAL 6 DAY, NOW() - INTERVAL 6 DAY),
(7, '兼职信息汇总', '收集了一些兼职信息，有需要的同学可以看看。', 7, '000007', '摄影爱好者', '生活', NULL, 45, 11, NOW() - INTERVAL 7 DAY, NOW() - INTERVAL 7 DAY),
(8, '社团招新通知', '各个社团已经开始招新了，有兴趣的同学可以报名参加。', 8, '000008', '美食家', '活动', NULL, 38, 10, NOW() - INTERVAL 8 DAY, NOW() - INTERVAL 8 DAY),
(9, '校园网络升级公告', '校园网络即将升级，届时可能会有短暂断网。', 9, '000009', '旅行达人', '公告', NULL, 22, 6, NOW() - INTERVAL 9 DAY, NOW() - INTERVAL 9 DAY),
(10, '考试周复习技巧', '分享一些高效复习的方法，希望能帮到大家。', 10, '000010', '音乐控', '学习', NULL, 51, 14, NOW() - INTERVAL 10 DAY, NOW() - INTERVAL 10 DAY),
(11, '校园歌手大赛报名', '一年一度的校园歌手大赛开始报名了，欢迎热爱音乐的同学参加！', 1, '000001', '小明', '活动', NULL, 48, 13, NOW() - INTERVAL 11 DAY, NOW() - INTERVAL 11 DAY),
(12, '二手教材转让', '有几本二手教材想要转让，价格从优。', 2, '000002', '小红', '交易', NULL, 15, 4, NOW() - INTERVAL 12 DAY, NOW() - INTERVAL 12 DAY),
(13, '计算机学院讲座通知', '本周五下午有知名企业技术讲座，欢迎参加！', 3, '000003', '学霸君', '学习', NULL, 36, 8, NOW() - INTERVAL 13 DAY, NOW() - INTERVAL 13 DAY),
(14, '校园美食节活动', '校园美食节即将举办，各类美食等你来尝！', 4, '000004', '运动健将', '活动', NULL, 29, 7, NOW() - INTERVAL 14 DAY, NOW() - INTERVAL 14 DAY),
(15, '图书馆新增自习室', '图书馆新增了安静自习室，学习环境更好了。', 5, '000005', '程序猿', '学习', NULL, 41, 10, NOW() - INTERVAL 15 DAY, NOW() - INTERVAL 15 DAY),
(16, '校园志愿者招募', '招募校园志愿者，欢迎有爱心的同学加入。', 6, '000006', '文艺青年', '活动', NULL, 33, 9, NOW() - INTERVAL 16 DAY, NOW() - INTERVAL 16 DAY),
(17, '期末考试安排通知', '本学期期末考试安排已公布，请同学们及时查看。', 7, '000007', '摄影爱好者', '公告', NULL, 55, 16, NOW() - INTERVAL 17 DAY, NOW() - INTERVAL 17 DAY),
(18, '校园摄影比赛', '校园摄影比赛开始征稿，记录美好校园生活。', 8, '000008', '美食家', '活动', NULL, 27, 6, NOW() - INTERVAL 18 DAY, NOW() - INTERVAL 18 DAY),
(19, '健身房开放时间调整', '健身房开放时间有所调整，请同学们注意。', 9, '000009', '旅行达人', '生活', NULL, 19, 4, NOW() - INTERVAL 19 DAY, NOW() - INTERVAL 19 DAY),
(20, '元旦晚会节目征集', '元旦晚会现征集各类节目，欢迎同学们踊跃报名！', 10, '000010', '音乐控', '活动', NULL, 44, 12, NOW() - INTERVAL 20 DAY, NOW() - INTERVAL 20 DAY);

-- 插入测试评论
INSERT INTO comments (id, post_id, user_id, username, nickname, content, create_time) VALUES 
(1, 1, 2, '000002', '小红', '顶一个！', NOW() - INTERVAL 10 HOUR),
(2, 1, 3, '000003', '学霸君', '谢谢分享！', NOW() - INTERVAL 8 HOUR),
(3, 2, 1, '000001', '小明', '很实用', NOW() - INTERVAL 1 DAY),
(4, 2, 4, '000004', '运动健将', '已收藏', NOW() - INTERVAL 20 HOUR),
(5, 3, 5, '000005', '程序猿', '支持一下', NOW() - INTERVAL 2 DAY),
(6, 4, 6, '000006', '文艺青年', '感谢楼主', NOW() - INTERVAL 3 DAY),
(7, 5, 7, '000007', '摄影爱好者', '很有帮助', NOW() - INTERVAL 4 DAY),
(8, 6, 8, '000008', '美食家', '不错不错', NOW() - INTERVAL 5 DAY),
(9, 7, 9, '000009', '旅行达人', '谢谢分享！', NOW() - INTERVAL 6 DAY),
(10, 8, 10, '000010', '音乐控', '顶一个！', NOW() - INTERVAL 7 DAY),
(11, 9, 1, '000001', '小明', '支持一下', NOW() - INTERVAL 8 DAY),
(12, 10, 2, '000002', '小红', '感谢楼主', NOW() - INTERVAL 9 DAY),
(13, 11, 3, '000003', '学霸君', '很实用', NOW() - INTERVAL 10 DAY),
(14, 12, 4, '000004', '运动健将', '已收藏', NOW() - INTERVAL 11 DAY),
(15, 13, 5, '000005', '程序猿', '不错不错', NOW() - INTERVAL 12 DAY);

-- 插入测试点赞
INSERT INTO likes (id, user_id, post_id, create_time) VALUES 
(1, 1, 2, NOW() - INTERVAL 1 DAY),
(2, 1, 3, NOW() - INTERVAL 1 DAY),
(3, 1, 5, NOW() - INTERVAL 1 DAY),
(4, 2, 1, NOW() - INTERVAL 2 DAY),
(5, 2, 4, NOW() - INTERVAL 2 DAY),
(6, 2, 6, NOW() - INTERVAL 2 DAY),
(7, 3, 2, NOW() - INTERVAL 3 DAY),
(8, 3, 5, NOW() - INTERVAL 3 DAY),
(9, 4, 1, NOW() - INTERVAL 4 DAY),
(10, 4, 7, NOW() - INTERVAL 4 DAY),
(11, 5, 3, NOW() - INTERVAL 5 DAY),
(12, 5, 8, NOW() - INTERVAL 5 DAY),
(13, 6, 4, NOW() - INTERVAL 6 DAY),
(14, 6, 9, NOW() - INTERVAL 6 DAY),
(15, 7, 5, NOW() - INTERVAL 7 DAY),
(16, 8, 6, NOW() - INTERVAL 8 DAY),
(17, 9, 10, NOW() - INTERVAL 9 DAY),
(18, 10, 11, NOW() - INTERVAL 10 DAY),
(19, 1, 12, NOW() - INTERVAL 11 DAY),
(20, 2, 13, NOW() - INTERVAL 12 DAY);

-- 查看生成的数据
SELECT '用户数量:' AS info, COUNT(*) AS count FROM users
UNION ALL
SELECT '帖子数量:', COUNT(*) FROM posts
UNION ALL
SELECT '评论数量:', COUNT(*) FROM comments
UNION ALL
SELECT '点赞数量:', COUNT(*) FROM likes;
