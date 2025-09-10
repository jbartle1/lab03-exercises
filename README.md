# Find All Duplicates

Write a function (in Python) or method (in Java) that accepts a list of integers 
and returns a list of only those integers that appear more than once.

# Describe Different Approaches to Solving This Problem

There is the nested loop approach which compares each element in the list with all that follow it. If something
appears more than once, and hasn't been recorded it'll be added to the result list. This meathod is easier to understand
but is less efficient than the alternative way when there are a large quantity of elements.

The other method uses a dictionary that counts the times that every element appears in the list and will update count
for every number. While this method is more efficient and will scale better, it may require more memory to store the
dictionary. Ultimately, the first solution would likely be more ideal for smaller lists while the latter better for
larger ones.
