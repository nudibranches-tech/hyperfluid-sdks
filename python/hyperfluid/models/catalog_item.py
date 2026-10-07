# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CatalogItem(BaseModel):
    """A pre-baked agent the user can pick from the dropdown. The catalog is the
    built-in defaults below MERGED with any `Agent` custom resources an org has
    applied; the frontend renders one option per entry and keys the workspace
    layout off `layout`."""

    default_system_prompt: str

    description: str

    id: str

    layout: str
    """Workspace layout the console renders for this agent's sessions:
    `code` | `cve` | `redteam` | `review` | `test`. Unknown values fall
    back to the conversational `code` layout on the frontend."""

    name: str

    scan_prompt: str | None = None
    """Optional one-click scan prompt the dashboard layouts send. `None` for
    the built-ins (they use their own baked-in prompt)."""
