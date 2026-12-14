# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .capability_view import CapabilityView
    from .edge import Edge
    from .example_state import ExampleState
    from .interface import Interface
    from .item_origin import ItemOrigin
    from .item_record import ItemRecord
    from .part_view import PartView
    from .resource import Resource
    from .spec import Spec
    from .spec_file import SpecFile


@dataclasses.dataclass(kw_only=True)
class SpecView(BaseModel):
    """The Spec of a product at one commit, read from its repository."""

    capabilities: list[CapabilityView]

    commit_sha: str
    """The commit the Spec was read at."""

    drift: list[str]
    """Where the Parts `yggdrasil.yaml` builds and the Parts `nodes.yaml` declares differ, one line
    each (`parts_drift`). Shown beside the Spec; it never blocks a Change."""

    edges: list[Edge]

    examples: list[ExampleState]
    """What the runs of Preview say about each Example: only a run the console made makes one Checked."""

    files: list[SpecFile]

    interfaces: list[Interface]

    issues: list[str]
    """Everything wrong in the files."""

    items: list[ItemRecord]
    """Every item of the Spec with the file it is written in: what lets a reader group the items
    by capability (a capability's `spec_path` and `technical_path` are those files)."""

    origins: list[ItemOrigin]
    """Where each item comes from: the versions that added and changed it, and since which release."""

    parts: list[PartView]

    resources: list[Resource]

    spec: Spec

    spec_hash: str

    versions: list[int]
    """The Spec versions the product records, oldest first: the ones a reader may open."""

    version: int | None = None
    """The Spec version of `main` at that commit; absent for the head of a Change's branch."""
