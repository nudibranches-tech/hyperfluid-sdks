# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RestoreFlinkHfDeploymentRequest(BaseModel):
    """The `RestoreFlinkHfDeploymentRequest` object."""

    savepoint_id: UUID


class RestoreFlinkHfDeploymentRequestParam(t.TypedDict):
    """The JSON of :class:`RestoreFlinkHfDeploymentRequest` as a dict, keyed by its JSON names: methods take either."""

    savepoint_id: UUID
