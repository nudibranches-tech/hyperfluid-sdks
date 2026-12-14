# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DescribeProposalInterfaceVariant(BaseModel):
    """An Interface file, `interfaces/<file>`."""

    content: str

    file: str

    type: t.Literal["interface"] = "interface"
