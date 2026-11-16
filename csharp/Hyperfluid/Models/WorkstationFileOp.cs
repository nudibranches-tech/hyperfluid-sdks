// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Which IDE file operation a [<c>WorkstationFileAccessLog</c>] records.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<WorkstationFileOp>))]
public readonly partial record struct WorkstationFileOp(string Value) : IStringEnum<WorkstationFileOp>
{
    /// <summary><c>read</c></summary>
    public static WorkstationFileOp Read { get; } = new("read");

    /// <summary><c>write</c></summary>
    public static WorkstationFileOp Write { get; } = new("write");

    /// <summary><c>upload</c></summary>
    public static WorkstationFileOp Upload { get; } = new("upload");

    /// <summary><c>download</c></summary>
    public static WorkstationFileOp Download { get; } = new("download");

    /// <summary><c>move</c></summary>
    public static WorkstationFileOp Move { get; } = new("move");

    /// <summary><c>delete</c></summary>
    public static WorkstationFileOp Delete { get; } = new("delete");

    /// <summary><c>search</c></summary>
    public static WorkstationFileOp Search { get; } = new("search");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "read" or "write" or "upload" or "download" or "move" or "delete" or "search";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>read</c></summary>
        public const string Read = "read";

        /// <summary><c>write</c></summary>
        public const string Write = "write";

        /// <summary><c>upload</c></summary>
        public const string Upload = "upload";

        /// <summary><c>download</c></summary>
        public const string Download = "download";

        /// <summary><c>move</c></summary>
        public const string Move = "move";

        /// <summary><c>delete</c></summary>
        public const string Delete = "delete";

        /// <summary><c>search</c></summary>
        public const string Search = "search";
    }

    static WorkstationFileOp IStringEnum<WorkstationFileOp>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator WorkstationFileOp(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
