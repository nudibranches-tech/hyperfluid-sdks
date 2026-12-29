// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Why the caller cannot ask for a temporary password now.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<TemporaryPasswordUnavailableReason>))]
public readonly partial record struct TemporaryPasswordUnavailableReason(string Value)
    : IStringEnum<TemporaryPasswordUnavailableReason>
{
    /// <summary><c>identity_login_unavailable</c></summary>
    public static TemporaryPasswordUnavailableReason IdentityLoginUnavailable { get; } =
        new("identity_login_unavailable");

    /// <summary><c>rule_forbids</c></summary>
    public static TemporaryPasswordUnavailableReason RuleForbids { get; } = new("rule_forbids");

    /// <summary><c>pooler</c></summary>
    public static TemporaryPasswordUnavailableReason Pooler { get; } = new("pooler");

    /// <summary><c>role_conflict</c></summary>
    public static TemporaryPasswordUnavailableReason RoleConflict { get; } = new("role_conflict");

    /// <summary><c>frozen</c></summary>
    public static TemporaryPasswordUnavailableReason Frozen { get; } = new("frozen");

    /// <summary><c>not_ready</c></summary>
    public static TemporaryPasswordUnavailableReason NotReady { get; } = new("not_ready");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "identity_login_unavailable"
                or "rule_forbids"
                or "pooler"
                or "role_conflict"
                or "frozen"
                or "not_ready";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>identity_login_unavailable</c></summary>
        public const string IdentityLoginUnavailable = "identity_login_unavailable";

        /// <summary><c>rule_forbids</c></summary>
        public const string RuleForbids = "rule_forbids";

        /// <summary><c>pooler</c></summary>
        public const string Pooler = "pooler";

        /// <summary><c>role_conflict</c></summary>
        public const string RoleConflict = "role_conflict";

        /// <summary><c>frozen</c></summary>
        public const string Frozen = "frozen";

        /// <summary><c>not_ready</c></summary>
        public const string NotReady = "not_ready";
    }

    static TemporaryPasswordUnavailableReason IStringEnum<TemporaryPasswordUnavailableReason>.FromValue(string value) =>
        new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator TemporaryPasswordUnavailableReason(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
