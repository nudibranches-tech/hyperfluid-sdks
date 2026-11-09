# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .session_workspace_request import (
        SessionWorkspaceRequest,
        SessionWorkspaceRequestParam,
    )


@dataclasses.dataclass(kw_only=True)
class CreateSessionRequest(BaseModel):
    """The `CreateSessionRequest` object."""

    catalog_id: str
    """Id of a `CatalogItem` returned from the catalog endpoint."""

    workspace: SessionWorkspaceRequest | SessionWorkspaceRequestParam | None | Unset = (
        UNSET
    )


class _CreateSessionRequestParamRequired(t.TypedDict):
    catalog_id: str
    """Id of a `CatalogItem` returned from the catalog endpoint."""


class CreateSessionRequestParam(_CreateSessionRequestParamRequired, total=False):
    """The JSON of :class:`CreateSessionRequest` as a dict, keyed by its JSON names: methods take either."""

    workspace: SessionWorkspaceRequest | SessionWorkspaceRequestParam | None
