// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ArchiveOperationType>))]
public readonly partial record struct ArchiveOperationType(string Value) : IStringEnum<ArchiveOperationType>
{
    /// <summary><c>import</c></summary>
    public static ArchiveOperationType Import { get; } = new("import");

    /// <summary><c>export</c></summary>
    public static ArchiveOperationType Export { get; } = new("export");

    /// <summary><c>copy</c></summary>
    public static ArchiveOperationType Copy { get; } = new("copy");

    /// <summary><c>move</c></summary>
    public static ArchiveOperationType Move { get; } = new("move");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "import" or "export" or "copy" or "move";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>import</c></summary>
        public const string Import = "import";

        /// <summary><c>export</c></summary>
        public const string Export = "export";

        /// <summary><c>copy</c></summary>
        public const string Copy = "copy";

        /// <summary><c>move</c></summary>
        public const string Move = "move";
    }

    static ArchiveOperationType IStringEnum<ArchiveOperationType>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ArchiveOperationType(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
