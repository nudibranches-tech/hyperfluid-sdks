# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .test_oci_login_failure_reason import TestOciLoginFailureReason


@dataclasses.dataclass(kw_only=True)
class TestOciLoginFailure(BaseModel):
    """The `TestOciLoginFailure` object."""

    code: str

    message: str

    reason: TestOciLoginFailureReason

    registry: str
