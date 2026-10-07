# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .test_oci_login_failure import TestOciLoginFailure
    from .test_oci_login_verdict import TestOciLoginVerdict


@dataclasses.dataclass(kw_only=True)
class TestOciLoginResponse(BaseModel):
    """The `TestOciLoginResponse` object."""

    ok: bool
    """`true` when the registry validated the credentials or accepted the
    request anonymously; `false` for any structured login failure."""

    failure: TestOciLoginFailure | None = None

    verdict: TestOciLoginVerdict | None = None
