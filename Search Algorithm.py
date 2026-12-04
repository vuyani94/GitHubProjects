def find_target(arr, target):
    """
    Find the first occurrence of target in the array using linear search.
    
    Parameters:
        arr (list): The list to search in.
        target: The value to search for.
    
    Returns:
        int: Index of the first occurrence if found, otherwise -1.
    """
    if arr is None:
        return -1
    for i, value in enumerate(arr):
        if value == target:
            return i
    return -1

def main():
    # Example usage
    array = [4, 2, 7, 1, 9, 3]
    target = 7
    index = find_target(array, target)
    if index != -1:
        print(f"Target {target} found at index {index}.")
    else:
        print(f"Target {target} not found in the array.")
    
    # Test with a value not in the array
    target2 = 5
    index2 = find_target(array, target2)
    if index2 != -1:
        print(f"Target {target2} found at index {index2}.")
    else:
        print(f"Target {target2} not found in the array.")

if __name__ == "__main__":
    main()