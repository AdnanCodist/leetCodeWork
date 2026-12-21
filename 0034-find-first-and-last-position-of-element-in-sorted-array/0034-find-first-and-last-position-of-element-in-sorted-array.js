/**
 * @param {number[]} nums
 * @param {number} target
 * @return {number[]}
 */

var searchRange = function(nums, target) {
    let first = findFirst(nums, target);
    let last = findLast(nums, target);

    return [first, last];
};

var findFirst = function(arr, target) {
    let n = arr.length;
    let lo = 0;
    let hi = n - 1;
    let ans = -1;

    while (lo <= hi) {
        let mid = lo + Math.floor((hi - lo) / 2);

        if (arr[mid] === target) {
            ans = mid;
            hi = mid - 1;
        } 
        else if (arr[mid] < target) {
            lo = mid + 1;
        } 
        else {
            hi = mid - 1;
        }
    }

    return ans;
};

var findLast = function(arr, target) {
    let n = arr.length;
    let lo = 0;
    let hi = n - 1;
    let ans = -1;

    while (lo <= hi) {
        let mid = lo + Math.floor((hi - lo) / 2);

        if (arr[mid] === target) {
            ans = mid;
            lo = mid + 1;
        } 
        else if (arr[mid] < target) {
            lo = mid + 1;
        } 
        else {
            hi = mid - 1;
        }
    }

    return ans;
};