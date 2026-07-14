const { get } = require('../../../utils/request');
const { formatTime } = require('../../../utils/util');

Page({
  data: {
    topic: null
  },

  onLoad(options) {
    this.loadTopic(options.id);
  },

  loadTopic(id) {
    get(`/api/student/topic/detail/${id}`).then(data => {
      this.setData({ topic: data });
    });
  },

  selectTopic(e) {
    const topicId = this.data.topic.id;
    wx.showActionSheet({
      itemList: ['第一志愿', '第二志愿', '第三志愿'],
      success: (res) => {
        const orderNum = res.tapIndex + 1;
        const { post } = require('../../../utils/request');
        post('/api/student/topic/select', { topicId, orderNum }).then(() => {
          wx.showToast({ title: '选题成功', icon: 'success' });
          wx.navigateBack();
        });
      }
    });
  }
});
