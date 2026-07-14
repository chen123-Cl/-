const formatTime = (date) => {
  if (!date) return '';
  const d = new Date(date);
  const year = d.getFullYear();
  const month = (d.getMonth() + 1).toString().padStart(2, '0');
  const day = d.getDate().toString().padStart(2, '0');
  const hour = d.getHours().toString().padStart(2, '0');
  const minute = d.getMinutes().toString().padStart(2, '0');
  return `${year}-${month}-${day} ${hour}:${minute}`;
};

const formatDate = (date) => {
  if (!date) return '';
  const d = new Date(date);
  const year = d.getFullYear();
  const month = (d.getMonth() + 1).toString().padStart(2, '0');
  const day = d.getDate().toString().padStart(2, '0');
  return `${year}-${month}-${day}`;
};

const getStatusText = (status) => {
  const map = {
    0: '待审核',
    1: '已通过',
    2: '不通过'
  };
  return map[status] || '未知';
};

const getStatusClass = (status) => {
  const map = {
    0: 'tag-pending',
    1: 'tag-pass',
    2: 'tag-reject'
  };
  return map[status] || '';
};

const getRoleText = (role) => {
  const map = {
    0: '管理员',
    1: '教师',
    2: '学生'
  };
  return map[role] || '未知';
};

module.exports = {
  formatTime,
  formatDate,
  getStatusText,
  getStatusClass,
  getRoleText
};
