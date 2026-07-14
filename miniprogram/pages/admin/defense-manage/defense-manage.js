const { get, post } = require('../../../utils/request');

Page({
  data: {
    batches: [],
    groups: [],
    selectedBatch: null,
    showBatchForm: false,
    showGroupForm: false,
    batchForm: { name: '', year: '', startTime: '', endTime: '' },
    groupForm: { groupName: '', location: '', defenseTime: '' },
    loading: false
  },

  onLoad() {
    this.loadBatches();
  },

  loadBatches() {
    this.setData({ loading: true });
    get('/api/admin/defense/batch/list').then(data => {
      this.setData({ batches: data || [], loading: false });
    });
  },

  selectBatch(e) {
    const batch = e.currentTarget.dataset.item;
    this.setData({ selectedBatch: batch });
    this.loadGroups(batch.id);
  },

  loadGroups(batchId) {
    get(`/api/admin/defense/group/list/${batchId}`).then(data => {
      this.setData({ groups: data || [] });
    });
  },

  toggleBatchForm() {
    this.setData({ showBatchForm: !this.data.showBatchForm });
  },

  toggleGroupForm() {
    this.setData({ showGroupForm: !this.data.showGroupForm });
  },

  onBatchInput(e) {
    const field = e.currentTarget.dataset.field;
    this.setData({ [`batchForm.${field}`]: e.detail.value });
  },

  onGroupInput(e) {
    const field = e.currentTarget.dataset.field;
    this.setData({ [`groupForm.${field}`]: e.detail.value });
  },

  submitBatch() {
    post('/api/admin/defense/batch', this.data.batchForm).then(() => {
      wx.showToast({ title: '添加成功', icon: 'success' });
      this.setData({ showBatchForm: false });
      this.loadBatches();
    });
  },

  submitGroup() {
    const form = { ...this.data.groupForm, batchId: this.data.selectedBatch.id };
    post('/api/admin/defense/group', form).then(() => {
      wx.showToast({ title: '添加成功', icon: 'success' });
      this.setData({ showGroupForm: false });
      this.loadGroups(this.data.selectedBatch.id);
    });
  }
});
