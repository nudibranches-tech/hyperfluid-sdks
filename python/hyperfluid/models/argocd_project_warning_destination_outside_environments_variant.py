# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ArgocdProjectWarningDestinationOutsideEnvironmentsVariant(BaseModel):
    """The `ArgocdProjectWarningDestinationOutsideEnvironmentsVariant` object."""

    kind: t.Literal["destination_outside_environments"] = (
        "destination_outside_environments"
    )

    namespace: str

    name: str | None = None

    server: str | None = None
