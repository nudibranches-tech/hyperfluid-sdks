// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What the console, or the pod, found out about the credential.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ScmCredentialState>))]
public readonly partial record struct ScmCredentialState(string Value) : IStringEnum<ScmCredentialState>
{
    /// <summary><c>valid</c></summary>
    public static ScmCredentialState Valid { get; } = new("valid");

    /// <summary><c>expiring_soon</c></summary>
    public static ScmCredentialState ExpiringSoon { get; } = new("expiring_soon");

    /// <summary><c>expired</c></summary>
    public static ScmCredentialState Expired { get; } = new("expired");

    /// <summary><c>rejected</c></summary>
    public static ScmCredentialState Rejected { get; } = new("rejected");

    /// <summary><c>insufficient_scope</c></summary>
    public static ScmCredentialState InsufficientScope { get; } = new("insufficient_scope");

    /// <summary><c>restricted</c></summary>
    public static ScmCredentialState Restricted { get; } = new("restricted");

    /// <summary><c>unreachable</c></summary>
    public static ScmCredentialState Unreachable { get; } = new("unreachable");

    /// <summary><c>rate_limited</c></summary>
    public static ScmCredentialState RateLimited { get; } = new("rate_limited");

    /// <summary><c>missing</c></summary>
    public static ScmCredentialState Missing { get; } = new("missing");

    /// <summary><c>not_checkable</c></summary>
    public static ScmCredentialState NotCheckable { get; } = new("not_checkable");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "valid"
                or "expiring_soon"
                or "expired"
                or "rejected"
                or "insufficient_scope"
                or "restricted"
                or "unreachable"
                or "rate_limited"
                or "missing"
                or "not_checkable";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>valid</c></summary>
        public const string Valid = "valid";

        /// <summary><c>expiring_soon</c></summary>
        public const string ExpiringSoon = "expiring_soon";

        /// <summary><c>expired</c></summary>
        public const string Expired = "expired";

        /// <summary><c>rejected</c></summary>
        public const string Rejected = "rejected";

        /// <summary><c>insufficient_scope</c></summary>
        public const string InsufficientScope = "insufficient_scope";

        /// <summary><c>restricted</c></summary>
        public const string Restricted = "restricted";

        /// <summary><c>unreachable</c></summary>
        public const string Unreachable = "unreachable";

        /// <summary><c>rate_limited</c></summary>
        public const string RateLimited = "rate_limited";

        /// <summary><c>missing</c></summary>
        public const string Missing = "missing";

        /// <summary><c>not_checkable</c></summary>
        public const string NotCheckable = "not_checkable";
    }

    static ScmCredentialState IStringEnum<ScmCredentialState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ScmCredentialState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
