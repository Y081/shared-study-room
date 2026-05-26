/**
 * 日期时间格式化工具类
 */

/**
 * 格式化日期为 YYYY-MM-DD
 * @param {String|Date} dateStr - 日期字符串或Date对象
 * @returns {String} 格式化后的日期
 */
export function formatDate(dateStr) {
  if (!dateStr) return '';
  const date = new Date(dateStr);
  if (isNaN(date.getTime())) return dateStr;

  const year = date.getFullYear();
  const month = String(date.getMonth() + 1).padStart(2, '0');
  const day = String(date.getDate()).padStart(2, '0');
  return `${year}-${month}-${day}`;
}

/**
 * 格式化时间为 HH:mm
 * @param {String|Date} dateStr - 日期字符串或Date对象
 * @returns {String} 格式化后的时间
 */
export function formatTime(dateStr) {
  if (!dateStr) return '';
  const date = new Date(dateStr);
  if (isNaN(date.getTime())) return dateStr;

  const hours = String(date.getHours()).padStart(2, '0');
  const minutes = String(date.getMinutes()).padStart(2, '0');
  return `${hours}:${minutes}`;
}

/**
 * 格式化日期时间为 YYYY-MM-DD HH:mm:ss
 * @param {String|Date} dateStr - 日期字符串或Date对象
 * @returns {String} 格式化后的日期时间
 */
export function formatDateTime(dateStr) {
  if (!dateStr) return '';
  const date = new Date(dateStr);
  if (isNaN(date.getTime())) return dateStr;

  const year = date.getFullYear();
  const month = String(date.getMonth() + 1).padStart(2, '0');
  const day = String(date.getDate()).padStart(2, '0');
  const hours = String(date.getHours()).padStart(2, '0');
  const minutes = String(date.getMinutes()).padStart(2, '0');
  const seconds = String(date.getSeconds()).padStart(2, '0');
  return `${year}-${month}-${day} ${hours}:${minutes}:${seconds}`;
}

/**
 * 格式化日期时间为 YYYY-MM-DD HH:mm
 * @param {String|Date} dateStr - 日期字符串或Date对象
 * @returns {String} 格式化后的日期时间
 */
export function formatDateTimeMinute(dateStr) {
  if (!dateStr) return '';
  const date = new Date(dateStr);
  if (isNaN(date.getTime())) return dateStr;

  const year = date.getFullYear();
  const month = String(date.getMonth() + 1).padStart(2, '0');
  const day = String(date.getDate()).padStart(2, '0');
  const hours = String(date.getHours()).padStart(2, '0');
  const minutes = String(date.getMinutes()).padStart(2, '0');
  return `${year}-${month}-${day} ${hours}:${minutes}`;
}

/**
 * 获取今天的日期 YYYY-MM-DD
 * @returns {String} 今天的日期
 */
export function getToday() {
  return formatDate(new Date());
}

/**
 * 获取当前时间 HH:mm:ss
 * @returns {String} 当前时间
 */
export function getCurrentTime() {
  const now = new Date();
  const hours = String(now.getHours()).padStart(2, '0');
  const minutes = String(now.getMinutes()).padStart(2, '0');
  const seconds = String(now.getSeconds()).padStart(2, '0');
  return `${hours}:${minutes}:${seconds}`;
}

/**
 * 计算两个时间之间的分钟数
 * @param {String|Date} startTime - 开始时间
 * @param {String|Date} endTime - 结束时间
 * @returns {Number} 分钟数
 */
export function calculateDuration(startTime, endTime) {
  const start = new Date(startTime);
  const end = new Date(endTime);
  const diff = end.getTime() - start.getTime();
  return Math.floor(diff / (1000 * 60));
}

/**
 * 判断是否是今天
 * @param {String|Date} dateStr - 日期字符串或Date对象
 * @returns {Boolean} 是否是今天
 */
export function isToday(dateStr) {
  if (!dateStr) return false;
  const date = new Date(dateStr);
  const today = new Date();
  return date.getFullYear() === today.getFullYear() &&
         date.getMonth() === today.getMonth() &&
         date.getDate() === today.getDate();
}

/**
 * 格式化相对时间（如：今天、昨天、3天前）
 * @param {String|Date} dateStr - 日期字符串或Date对象
 * @returns {String} 相对时间描述
 */
export function formatRelativeTime(dateStr) {
  if (!dateStr) return '';
  const date = new Date(dateStr);
  if (isNaN(date.getTime())) return dateStr;

  const now = new Date();
  const diff = now.getTime() - date.getTime();
  const days = Math.floor(diff / (1000 * 60 * 60 * 24));

  if (days === 0) return '今天';
  if (days === 1) return '昨天';
  if (days < 7) return `${days}天前`;
  if (days < 30) return `${Math.floor(days / 7)}周前`;
  if (days < 365) return `${Math.floor(days / 30)}个月前`;
  return `${Math.floor(days / 365)}年前`;
}

export default {
  formatDate,
  formatTime,
  formatDateTime,
  formatDateTimeMinute,
  getToday,
  getCurrentTime,
  calculateDuration,
  isToday,
  formatRelativeTime
};
