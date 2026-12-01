// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RequestClosure>))]
public readonly partial record struct RequestClosure(string Value) : IStringEnum<RequestClosure>
{
    /// <summary><c>rejected</c></summary>
    public static RequestClosure Rejected { get; } = new("rejected");

    /// <summary><c>cancelled</c></summary>
    public static RequestClosure Cancelled { get; } = new("cancelled");

    /// <summary><c>expired</c></summary>
    public static RequestClosure Expired { get; } = new("expired");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "rejected" or "cancelled" or "expired";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>rejected</c></summary>
        public const string Rejected = "rejected";

        /// <summary><c>cancelled</c></summary>
        public const string Cancelled = "cancelled";

        /// <summary><c>expired</c></summary>
        public const string Expired = "expired";
    }

    static RequestClosure IStringEnum<RequestClosure>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RequestClosure(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
