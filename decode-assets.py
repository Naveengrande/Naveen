import base64, pathlib
for line in pathlib.Path("assets.b64").read_text().splitlines():
    path,b64=line.split("\t")
    p=pathlib.Path(path); p.parent.mkdir(parents=True,exist_ok=True); p.write_bytes(base64.b64decode(b64))
    print("restored",path)
