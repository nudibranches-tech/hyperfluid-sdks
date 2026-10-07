# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .credential_location import CredentialLocation


@dataclasses.dataclass(kw_only=True)
class PipelineFieldReferenceCredentialVariant(BaseModel):
    """A credential the row is *about* but must never carry: where it lives,
    never what it is (#3691, #4002, #4237).

    The row's `value` is empty for this kind — there is deliberately nothing
    to show — and the console renders the sentence for [`CredentialLocation`]
    from its own locale file. #4002 put those sentences in `value` as
    backend-authored English, which an i18next console rendered verbatim; a
    discriminator is what the console can actually translate, and it does not
    grow a fourth hardcoded sentence the next time a credential takes this
    path."""

    kind: t.Literal["credential"] = "credential"

    location: CredentialLocation
