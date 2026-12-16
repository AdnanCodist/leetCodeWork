/**
 * @param {string[]} strs
 * @return {string[][]}
 */

var groupAnagrams = function (strs) {
    let map = new Map();

    for (let str of strs) {

        // Sort the characters of the string
        let key = str.split('').sort().join('');

        // If key doesn't exist, create an empty array
        if (!map.has(key)) {
            map.set(key, []);
        }

        // Add original string to its respective group
        map.get(key).push(str);
    }

    return Array.from(map.values());
};
