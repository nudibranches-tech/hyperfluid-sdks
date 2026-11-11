# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ImportSamlMetadataRequest(BaseModel):
    """The `ImportSamlMetadataRequest` object."""

    metadata_xml: str
    """The provider's SAML metadata document (an `EntityDescriptor`), e.g. the
    "Federation Metadata XML" of a Microsoft Entra ID application. At most 256 KiB."""


class ImportSamlMetadataRequestParam(t.TypedDict):
    """The JSON of :class:`ImportSamlMetadataRequest` as a dict, keyed by its JSON names: methods take either."""

    metadata_xml: str
    """The provider's SAML metadata document (an `EntityDescriptor`), e.g. the
    "Federation Metadata XML" of a Microsoft Entra ID application. At most 256 KiB."""
