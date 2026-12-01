// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CodeSandboxSizeDto>))]
public readonly partial record struct CodeSandboxSizeDto(string Value) : IStringEnum<CodeSandboxSizeDto>
{
    /// <summary><c>small</c></summary>
    public static CodeSandboxSizeDto Small { get; } = new("small");

    /// <summary><c>medium</c></summary>
    public static CodeSandboxSizeDto Medium { get; } = new("medium");

    /// <summary><c>large</c></summary>
    public static CodeSandboxSizeDto Large { get; } = new("large");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "small" or "medium" or "large";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>small</c></summary>
        public const string Small = "small";

        /// <summary><c>medium</c></summary>
        public const string Medium = "medium";

        /// <summary><c>large</c></summary>
        public const string Large = "large";
    }

    static CodeSandboxSizeDto IStringEnum<CodeSandboxSizeDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CodeSandboxSizeDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
