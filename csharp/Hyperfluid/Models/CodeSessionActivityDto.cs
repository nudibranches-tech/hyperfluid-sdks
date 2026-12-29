// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CodeSessionActivityDto>))]
public readonly partial record struct CodeSessionActivityDto(string Value) : IStringEnum<CodeSessionActivityDto>
{
    /// <summary><c>working</c></summary>
    public static CodeSessionActivityDto Working { get; } = new("working");

    /// <summary><c>waiting</c></summary>
    public static CodeSessionActivityDto Waiting { get; } = new("waiting");

    /// <summary><c>background</c></summary>
    public static CodeSessionActivityDto Background { get; } = new("background");

    /// <summary><c>idle</c></summary>
    public static CodeSessionActivityDto Idle { get; } = new("idle");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "working" or "waiting" or "background" or "idle";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>working</c></summary>
        public const string Working = "working";

        /// <summary><c>waiting</c></summary>
        public const string Waiting = "waiting";

        /// <summary><c>background</c></summary>
        public const string Background = "background";

        /// <summary><c>idle</c></summary>
        public const string Idle = "idle";
    }

    static CodeSessionActivityDto IStringEnum<CodeSessionActivityDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CodeSessionActivityDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
