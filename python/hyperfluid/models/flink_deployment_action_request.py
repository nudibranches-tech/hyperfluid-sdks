# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .flink_deployment_action import (
        FlinkDeploymentAction,
        FlinkDeploymentActionLiteral,
    )


@dataclasses.dataclass(kw_only=True)
class FlinkDeploymentActionRequest(BaseModel):
    """The `FlinkDeploymentActionRequest` object."""

    action: FlinkDeploymentAction | FlinkDeploymentActionLiteral


class FlinkDeploymentActionRequestParam(t.TypedDict):
    """The JSON of :class:`FlinkDeploymentActionRequest` as a dict, keyed by its JSON names: methods take either."""

    action: FlinkDeploymentAction | FlinkDeploymentActionLiteral
