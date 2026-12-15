# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AllowBuilderEgressRequest(BaseModel):
    """Allow one more host for the product's Builder sessions."""

    fqdn: str
    """A host name (`registry.npmjs.org`) or a wildcard of at least two labels (`*.example.com`)."""


class AllowBuilderEgressRequestParam(t.TypedDict):
    """The JSON of :class:`AllowBuilderEgressRequest` as a dict, keyed by its JSON names: methods take either."""

    fqdn: str
    """A host name (`registry.npmjs.org`) or a wildcard of at least two labels (`*.example.com`)."""
