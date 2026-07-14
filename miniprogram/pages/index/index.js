const app = getApp();
const { getRoleText } = require('../../utils/util');

Page({
  data: {
    userInfo: null,
    role: -1,
    roleText: '',
    menus: []
  },

  onLoad() {
    if (!app.globalData.token) {
      wx.redirectTo({ url: '/pages/login/login' });
      return;
    }
    this.setData({
      userInfo: app.globalData.userInfo,
      role: app.globalData.role,
      roleText: getRoleText(app.globalData.role)
    });
    this.initMenus();
  },

  initMenus() {
    const role = this.data.role;
    let menus = [];

    if (role === 2) {
      menus = [
        { title: '选题列表', icon: '📋', bg: 'linear-gradient(135deg, #a18cd1, #fbc2eb)', url: '/pages/student/topic-list/topic-list' },
        { title: '我的选题', icon: '⭐', bg: 'linear-gradient(135deg, #f6d365, #fda085)', url: '/pages/student/my-topic/my-topic' },
        { title: '开题报告', icon: '📝', bg: 'linear-gradient(135deg, #84fab0, #8fd3f4)', url: '/pages/student/proposal/proposal' },
        { title: '中期检查', icon: '✅', bg: 'linear-gradient(135deg, #a1c4fd, #c2e9fb)', url: '/pages/student/midterm/midterm' },
        { title: '论文提交', icon: '📄', bg: 'linear-gradient(135deg, #ffecd2, #fcb69f)', url: '/pages/student/thesis/thesis' },
        { title: '答辩信息', icon: '🎯', bg: 'linear-gradient(135deg, #ff9a9e, #fecfef)', url: '/pages/student/defense/defense' },
        { title: '我的成绩', icon: '📊', bg: 'linear-gradient(135deg, #89f7fe, #66a6ff)', url: '/pages/student/grade/grade' },
        { title: '公告通知', icon: '🔔', bg: 'linear-gradient(135deg, #fddb92, #d1fdff)', url: '/pages/student/announcement/announcement' }
      ];
    } else if (role === 1) {
      menus = [
        { title: '课题管理', icon: '📋', bg: 'linear-gradient(135deg, #a18cd1, #fbc2eb)', url: '/pages/teacher/topic-manage/topic-manage' },
        { title: '开题审核', icon: '📝', bg: 'linear-gradient(135deg, #84fab0, #8fd3f4)', url: '/pages/teacher/proposal-review/proposal-review' },
        { title: '中期审核', icon: '✅', bg: 'linear-gradient(135deg, #a1c4fd, #c2e9fb)', url: '/pages/teacher/midterm-review/midterm-review' },
        { title: '论文评阅', icon: '📄', bg: 'linear-gradient(135deg, #ffecd2, #fcb69f)', url: '/pages/teacher/thesis-review/thesis-review' },
        { title: '成绩管理', icon: '📊', bg: 'linear-gradient(135deg, #89f7fe, #66a6ff)', url: '/pages/teacher/score-manage/score-manage' },
        { title: '答辩评分', icon: '🎯', bg: 'linear-gradient(135deg, #ff9a9e, #fecfef)', url: '/pages/teacher/defense/defense' }
      ];
    } else if (role === 0) {
      menus = [
        { title: '用户管理', icon: '👥', bg: 'linear-gradient(135deg, #a18cd1, #fbc2eb)', url: '/pages/admin/user-manage/user-manage' },
        { title: '专业管理', icon: '🏫', bg: 'linear-gradient(135deg, #84fab0, #8fd3f4)', url: '/pages/admin/major-manage/major-manage' },
        { title: '班级管理', icon: '📚', bg: 'linear-gradient(135deg, #a1c4fd, #c2e9fb)', url: '/pages/admin/class-manage/class-manage' },
        { title: '课题管理', icon: '📋', bg: 'linear-gradient(135deg, #f6d365, #fda085)', url: '/pages/admin/topic-manage/topic-manage' },
        { title: '选题统计', icon: '📈', bg: 'linear-gradient(135deg, #89f7fe, #66a6ff)', url: '/pages/admin/topic-statistics/topic-statistics' },
        { title: '答辩管理', icon: '🎯', bg: 'linear-gradient(135deg, #ff9a9e, #fecfef)', url: '/pages/admin/defense-manage/defense-manage' },
        { title: '成绩统计', icon: '📊', bg: 'linear-gradient(135deg, #ffecd2, #fcb69f)', url: '/pages/admin/grade-statistics/grade-statistics' },
        { title: '公告管理', icon: '🔔', bg: 'linear-gradient(135deg, #fddb92, #d1fdff)', url: '/pages/admin/announcement/announcement' }
      ];
    }

    this.setData({ menus });
  },

  goToPage(e) {
    const url = e.currentTarget.dataset.url;
    wx.navigateTo({ url });
  },

  logout() {
    wx.showModal({
      title: '提示',
      content: '确定要退出登录吗？',
      success: (res) => {
        if (res.confirm) {
          wx.clearStorageSync();
          app.globalData.token = '';
          app.globalData.userInfo = null;
          app.globalData.role = -1;
          wx.redirectTo({ url: '/pages/login/login' });
        }
      }
    });
  }
});
