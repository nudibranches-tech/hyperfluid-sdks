# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .abort_incomplete_multipart_upload_input import (
        AbortIncompleteMultipartUploadInput,
        AbortIncompleteMultipartUploadInputParam,
    )
    from .lifecycle_expiration_input import (
        LifecycleExpirationInput,
        LifecycleExpirationInputParam,
    )
    from .lifecycle_filter_input import LifecycleFilterInput, LifecycleFilterInputParam
    from .lifecycle_rule_status_input import (
        LifecycleRuleStatusInput,
        LifecycleRuleStatusInputLiteral,
    )
    from .lifecycle_transition_input import (
        LifecycleTransitionInput,
        LifecycleTransitionInputParam,
    )
    from .noncurrent_version_expiration_input import (
        NoncurrentVersionExpirationInput,
        NoncurrentVersionExpirationInputParam,
    )
    from .noncurrent_version_transition_input import (
        NoncurrentVersionTransitionInput,
        NoncurrentVersionTransitionInputParam,
    )


@dataclasses.dataclass(kw_only=True)
class LifecycleRuleInput(BaseModel):
    """One lifecycle rule. Without an `id`, the console gives it one that
    depends only on the rule."""

    status: LifecycleRuleStatusInput

    abort_incomplete_multipart_upload: AbortIncompleteMultipartUploadInput | None = None

    expiration: LifecycleExpirationInput | None = None

    filter: LifecycleFilterInput | None = None

    id: str | None = None

    noncurrent_version_expiration: NoncurrentVersionExpirationInput | None = None

    noncurrent_version_transitions: list[NoncurrentVersionTransitionInput] | None = None

    transitions: list[LifecycleTransitionInput] | None = None


class _LifecycleRuleInputParamRequired(t.TypedDict):
    status: LifecycleRuleStatusInput | LifecycleRuleStatusInputLiteral


class LifecycleRuleInputParam(_LifecycleRuleInputParamRequired, total=False):
    """The JSON of :class:`LifecycleRuleInput` as a dict, keyed by its JSON names: methods take either."""

    abort_incomplete_multipart_upload: (
        AbortIncompleteMultipartUploadInput
        | AbortIncompleteMultipartUploadInputParam
        | None
    )

    expiration: LifecycleExpirationInput | LifecycleExpirationInputParam | None

    filter: LifecycleFilterInput | LifecycleFilterInputParam | None

    id: str | None

    noncurrent_version_expiration: (
        NoncurrentVersionExpirationInput | NoncurrentVersionExpirationInputParam | None
    )

    noncurrent_version_transitions: t.Sequence[
        NoncurrentVersionTransitionInput | NoncurrentVersionTransitionInputParam
    ]

    transitions: t.Sequence[LifecycleTransitionInput | LifecycleTransitionInputParam]
