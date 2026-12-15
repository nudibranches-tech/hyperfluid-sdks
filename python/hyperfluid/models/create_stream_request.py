# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .create_node_request import CreateNodeRequest, CreateNodeRequestParam


@dataclasses.dataclass(kw_only=True)
class CreateStreamRequest(BaseModel):
    """Create a node, step by step."""

    node: CreateNodeRequest | CreateNodeRequestParam

    build: bool | None = None
    """Then start the Builder on version 1 (a product made from a drafted Spec), as
    `POST .../changes/{change_id}/build` would."""

    draft_id: UUID | None | Unset = UNSET
    """The caller's saved New product the app is made from: once the app exists, the draft is
    marked as used for it (kept, its pages sending on to the app's)."""


class _CreateStreamRequestParamRequired(t.TypedDict):
    node: CreateNodeRequest | CreateNodeRequestParam


class CreateStreamRequestParam(_CreateStreamRequestParamRequired, total=False):
    """The JSON of :class:`CreateStreamRequest` as a dict, keyed by its JSON names: methods take either."""

    build: bool
    """Then start the Builder on version 1 (a product made from a drafted Spec), as
    `POST .../changes/{change_id}/build` would."""

    draft_id: UUID | None
    """The caller's saved New product the app is made from: once the app exists, the draft is
    marked as used for it (kept, its pages sending on to the app's)."""
