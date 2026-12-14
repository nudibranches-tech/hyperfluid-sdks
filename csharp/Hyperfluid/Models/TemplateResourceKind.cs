// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What a template's resource is on the platform.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<TemplateResourceKind>))]
public readonly partial record struct TemplateResourceKind(string Value) : IStringEnum<TemplateResourceKind>
{
    /// <summary><c>postgres</c></summary>
    public static TemplateResourceKind Postgres { get; } = new("postgres");

    /// <summary><c>bucket</c></summary>
    public static TemplateResourceKind Bucket { get; } = new("bucket");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "postgres" or "bucket";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>postgres</c></summary>
        public const string Postgres = "postgres";

        /// <summary><c>bucket</c></summary>
        public const string Bucket = "bucket";
    }

    static TemplateResourceKind IStringEnum<TemplateResourceKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator TemplateResourceKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
