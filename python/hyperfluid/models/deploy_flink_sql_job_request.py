# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DeployFlinkSqlJobRequest(BaseModel):
    """The `DeployFlinkSqlJobRequest` object."""

    name: str
    """The new deployment's name (same rules as a deployment's)."""

    parallelism: int

    statement: str
    """One `INSERT INTO` statement, at most 64 KiB, validated by the gateway's `EXPLAIN`."""


class DeployFlinkSqlJobRequestParam(t.TypedDict):
    """The JSON of :class:`DeployFlinkSqlJobRequest` as a dict, keyed by its JSON names: methods take either."""

    name: str
    """The new deployment's name (same rules as a deployment's)."""

    parallelism: int

    statement: str
    """One `INSERT INTO` statement, at most 64 KiB, validated by the gateway's `EXPLAIN`."""
