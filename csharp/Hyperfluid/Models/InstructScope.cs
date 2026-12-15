// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<InstructScope>))]
public readonly partial record struct InstructScope(string Value) : IStringEnum<InstructScope>
{
    /// <summary><c>add_here</c></summary>
    public static InstructScope AddHere { get; } = new("add_here");

    /// <summary><c>new_change</c></summary>
    public static InstructScope NewChange { get; } = new("new_change");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "add_here" or "new_change";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>add_here</c></summary>
        public const string AddHere = "add_here";

        /// <summary><c>new_change</c></summary>
        public const string NewChange = "new_change";
    }

    static InstructScope IStringEnum<InstructScope>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator InstructScope(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
