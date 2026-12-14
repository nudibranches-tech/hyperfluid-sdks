// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<Outcome>))]
public readonly partial record struct Outcome(string Value) : IStringEnum<Outcome>
{
    /// <summary><c>passed</c></summary>
    public static Outcome Passed { get; } = new("passed");

    /// <summary><c>failed</c></summary>
    public static Outcome Failed { get; } = new("failed");

    /// <summary><c>error</c></summary>
    public static Outcome Error { get; } = new("error");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "passed" or "failed" or "error";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>passed</c></summary>
        public const string Passed = "passed";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";

        /// <summary><c>error</c></summary>
        public const string Error = "error";
    }

    static Outcome IStringEnum<Outcome>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator Outcome(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
