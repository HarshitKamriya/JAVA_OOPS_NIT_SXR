import os

parent_folder = os.getcwd()
print(parent_folder)

for i,folder in enumerate(os.listdir(parent_folder),start=0):
    old_path = os.path.join(parent_folder,folder)

    if(os.path.isdir(old_path)):
        new_name = f"NIT_SXR_OOPS_JAVA_LAB_{i}"
        new_path = os.path.join(parent_folder,new_name)

        os.rename(old_path,new_path)
        print(f"Renamed: {folder} -> {new_name}")

        