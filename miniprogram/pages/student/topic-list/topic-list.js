const { get, post } = require('../../../utils/request');
const { formatDate } = require('../../../utils/util');

Page({
  data: {
    topicList: [],
    loading: false
  },

  onLoad() {
    this.loadTopics();
  },

  onPullDownRefresh() {
    this.loadTopics().then(() => {
      wx.stopPullDownRefresh();
    });
  },

  loadTopics() {
    this.setData({ loading: true });
    return get('/api/student/topic/list').then(data => {
      this.setData({
        topicList: data || [],
        loading: false
      });
    });
  },

  goToDetail(e) {
    const id = e.currentTarget.dataset.id;
    wx.navigateTo({ url: `/pages/student/topic-detail/topic-detail?id=${id}` });
  },

  selectTopic(e) {
    const topicId = e.currentTarget.dataset.id;
    wx.showActionSheet({
      itemList: ['第一志愿', '第二志愿', '第三志愿'],
      success: (res) => {
        const orderNum = res.tapIndex + 1;
        wx.showModal({
          title: '确认选择',
          content: `确定将该课题作为第${orderNum}志愿吗？`,
          success: (res2) => {
            if (res2.confirm) {
              post('/api/student/topic/select', { topicId, orderNum }).then(() => {
                wx.showToast({ title: '选题成功', icon: 'success' });
                this.loadTopics();
              });
            }
          }
        });
      }
    });
  }
});
