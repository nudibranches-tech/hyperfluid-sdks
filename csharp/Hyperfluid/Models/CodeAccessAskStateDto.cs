// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CodeAccessAskStateDto>))]
public readonly partial record struct CodeAccessAskStateDto(string Value) : IStringEnum<CodeAccessAskStateDto>
{
    /// <summary><c>pending</c></summary>
    public static CodeAccessAskStateDto Pending { get; } = new("pending");

    /// <summary><c>granted</c></summary>
    public static CodeAccessAskStateDto Granted { get; } = new("granted");

    /// <summary><c>denied</c></summary>
    public static CodeAccessAskStateDto Denied { get; } = new("denied");

    /// <summary><c>cancelled</c></summary>
    public static CodeAccessAskStateDto Cancelled { get; } = new("cancelled");

    /// <summary><c>revoked</c></summary>
    public static CodeAccessAskStateDto Revoked { get; } = new("revoked");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "pending" or "granted" or "denied" or "cancelled" or "revoked";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>pending</c></summary>
        public const string Pending = "pending";

        /// <summary><c>granted</c></summary>
        public const string Granted = "granted";

        /// <summary><c>denied</c></summary>
        public const string Denied = "denied";

        /// <summary><c>cancelled</c></summary>
        public const string Cancelled = "cancelled";

        /// <summary><c>revoked</c></summary>
        public const string Revoked = "revoked";
    }

    static CodeAccessAskStateDto IStringEnum<CodeAccessAskStateDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CodeAccessAskStateDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
