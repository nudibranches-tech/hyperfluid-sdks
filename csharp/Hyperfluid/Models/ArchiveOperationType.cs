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

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "import" or "export";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>import</c></summary>
        public const string Import = "import";

        /// <summary><c>export</c></summary>
        public const string Export = "export";
    }

    static ArchiveOperationType IStringEnum<ArchiveOperationType>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ArchiveOperationType(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
