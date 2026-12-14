// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<InvariantStatus>))]
public readonly partial record struct InvariantStatus(string Value) : IStringEnum<InvariantStatus>
{
    /// <summary><c>pass</c></summary>
    public static InvariantStatus Pass { get; } = new("pass");

    /// <summary><c>fail</c></summary>
    public static InvariantStatus Fail { get; } = new("fail");

    /// <summary><c>pending</c></summary>
    public static InvariantStatus Pending { get; } = new("pending");

    /// <summary><c>skipped</c></summary>
    public static InvariantStatus Skipped { get; } = new("skipped");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "pass" or "fail" or "pending" or "skipped";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>pass</c></summary>
        public const string Pass = "pass";

        /// <summary><c>fail</c></summary>
        public const string Fail = "fail";

        /// <summary><c>pending</c></summary>
        public const string Pending = "pending";

        /// <summary><c>skipped</c></summary>
        public const string Skipped = "skipped";
    }

    static InvariantStatus IStringEnum<InvariantStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator InvariantStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
