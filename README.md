## Getting Started

With Git installed, open a terminal and run these commands. Replace the example URL with the repository you want:

```sh
git clone https://github.com/username/repository.git
cd repository
```

Cloning downloads a copy of the repository. You only need to do this once per computer. The `cd` command enters the cloned folder, so use your repository's folder name if it's different.

## Before Working

Make sure you're in the repository folder, then get the latest changes before you start:

```sh
git pull
```

## After Making Changes

Save your files and check `git status` before committing so you know what you're including:

```sh
git status
git add .
git commit -m "Describe what you changed"
git pull --rebase
git push
```

Use a message that says what you actually changed. Committing saves your work on your computer. Pushing uploads those commits to GitHub.

## What the Commands Do

- `git status` shows what's changed and what's staged for the next commit.
- `git pull` gets the latest changes for your branch and combines them with your local work.
- `git add .` stages new, changed, and deleted files for the next commit, except ignored files. Staging means choosing what goes into the commit.
- `git commit -m` saves the staged changes locally with the message you provide.
- `git pull --rebase` gets the latest commits and puts your local commits on top, as if you made them after those updates.
- `git push` uploads your commits to GitHub.

## Common Problems

- **Push rejected:** If someone else pushed first, run `git pull --rebase`, then try `git push` again.
- **Merge conflict:** Open the files Git lists, decide which changes to keep, and remove the conflict markers (`<<<<<<<`, `=======`, `>>>>>>>`). Save and run `git add .`. If you were rebasing, run `git rebase --continue`; if you were merging, run `git commit`. Once that's finished, push again.
