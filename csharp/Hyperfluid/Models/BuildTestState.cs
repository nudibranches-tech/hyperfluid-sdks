// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<BuildTestState>))]
public readonly partial record struct BuildTestState(string Value) : IStringEnum<BuildTestState>
{
    /// <summary><c>passed</c></summary>
    public static BuildTestState Passed { get; } = new("passed");

    /// <summary><c>failed</c></summary>
    public static BuildTestState Failed { get; } = new("failed");

    /// <summary><c>skipped</c></summary>
    public static BuildTestState Skipped { get; } = new("skipped");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "passed" or "failed" or "skipped";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>passed</c></summary>
        public const string Passed = "passed";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";

        /// <summary><c>skipped</c></summary>
        public const string Skipped = "skipped";
    }

    static BuildTestState IStringEnum<BuildTestState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator BuildTestState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
