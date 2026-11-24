// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AttemptStatus>))]
public readonly partial record struct AttemptStatus(string Value) : IStringEnum<AttemptStatus>
{
    /// <summary><c>covered</c></summary>
    public static AttemptStatus Covered { get; } = new("covered");

    /// <summary><c>candidate</c></summary>
    public static AttemptStatus Candidate { get; } = new("candidate");

    /// <summary><c>blocked</c></summary>
    public static AttemptStatus Blocked { get; } = new("blocked");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "covered" or "candidate" or "blocked";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>covered</c></summary>
        public const string Covered = "covered";

        /// <summary><c>candidate</c></summary>
        public const string Candidate = "candidate";

        /// <summary><c>blocked</c></summary>
        public const string Blocked = "blocked";
    }

    static AttemptStatus IStringEnum<AttemptStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AttemptStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
