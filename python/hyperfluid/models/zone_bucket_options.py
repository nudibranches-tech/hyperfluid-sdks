# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .encryption_at_rest import EncryptionAtRest
    from .option_availability import OptionAvailability


@dataclasses.dataclass(kw_only=True)
class ZoneBucketOptions(BaseModel):
    """What the create page may offer on a bucket of one zone, decided by the
    same gates as the REST create and the bucket doors."""

    encryption_at_rest: EncryptionAtRest

    lifecycle: OptionAvailability

    lifecycle_transition_classes: list[str]
    """Transition targets the zone offers: its reported storage classes minus
    `STANDARD`. Empty: the editor hides transitions."""

    object_lock: OptionAvailability

    tags: OptionAvailability

    versioning: OptionAvailability
