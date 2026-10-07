# this file is @generated
import typing as t

from ..serialization import StrEnum


class PermissionReply(StrEnum):
    """How the user answered an opencode permission prompt. Mirrors opencode's
    reply endpoint contract: `once` allows this single invocation, `always`
    allows future invocations of the same action, `reject` denies it. Invalid
    values are rejected at deserialize time so the BFF never forwards garbage."""

    ONCE = "once"
    ALWAYS = "always"
    REJECT = "reject"


PermissionReplyLiteral: t.TypeAlias = t.Literal["once", "always", "reject"]
"""The values of :class:`PermissionReply`, which arguments take as plain strings too."""
