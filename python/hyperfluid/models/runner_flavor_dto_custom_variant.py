# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RunnerFlavorDtoCustomVariant(BaseModel):
    """Quantities of your own, inside the platform bounds. Kubernetes quantity
    strings: CPU as cores (`"2"`) or millicores (`"1500m"`), memory and
    disk with a binary suffix (`"6Gi"`). Rejected with a 400 naming the
    bound when outside `custom_bounds`."""

    cpu: str
    """Runner container CPU; the Docker sidecar gets half."""

    disk: str
    """Docker data root size (image layers, build cache)."""

    kind: t.Literal["custom"] = "custom"

    memory: str
    """Runner container memory; the Docker sidecar gets the same, so the
    pod costs twice this."""


class RunnerFlavorDtoCustomVariantParam(t.TypedDict):
    """The JSON of :class:`RunnerFlavorDtoCustomVariant` as a dict, keyed by its JSON names: methods take either."""

    cpu: str
    """Runner container CPU; the Docker sidecar gets half."""

    disk: str
    """Docker data root size (image layers, build cache)."""

    kind: t.Literal["custom"]

    memory: str
    """Runner container memory; the Docker sidecar gets the same, so the
    pod costs twice this."""
