// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How a run changed a file.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<InstructionFileStatus>))]
public readonly partial record struct InstructionFileStatus(string Value) : IStringEnum<InstructionFileStatus>
{
    /// <summary><c>added</c></summary>
    public static InstructionFileStatus Added { get; } = new("added");

    /// <summary><c>modified</c></summary>
    public static InstructionFileStatus Modified { get; } = new("modified");

    /// <summary><c>removed</c></summary>
    public static InstructionFileStatus Removed { get; } = new("removed");

    /// <summary><c>renamed</c></summary>
    public static InstructionFileStatus Renamed { get; } = new("renamed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "added" or "modified" or "removed" or "renamed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>added</c></summary>
        public const string Added = "added";

        /// <summary><c>modified</c></summary>
        public const string Modified = "modified";

        /// <summary><c>removed</c></summary>
        public const string Removed = "removed";

        /// <summary><c>renamed</c></summary>
        public const string Renamed = "renamed";
    }

    static InstructionFileStatus IStringEnum<InstructionFileStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator InstructionFileStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
