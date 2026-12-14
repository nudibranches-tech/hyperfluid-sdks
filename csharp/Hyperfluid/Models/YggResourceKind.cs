// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<YggResourceKind>))]
public readonly partial record struct YggResourceKind(string Value) : IStringEnum<YggResourceKind>
{
    /// <summary><c>postgres</c></summary>
    public static YggResourceKind Postgres { get; } = new("postgres");

    /// <summary><c>bucket</c></summary>
    public static YggResourceKind Bucket { get; } = new("bucket");

    /// <summary><c>secret</c></summary>
    public static YggResourceKind Secret { get; } = new("secret");

    /// <summary><c>model</c></summary>
    public static YggResourceKind Model { get; } = new("model");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "postgres" or "bucket" or "secret" or "model";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>postgres</c></summary>
        public const string Postgres = "postgres";

        /// <summary><c>bucket</c></summary>
        public const string Bucket = "bucket";

        /// <summary><c>secret</c></summary>
        public const string Secret = "secret";

        /// <summary><c>model</c></summary>
        public const string Model = "model";
    }

    static YggResourceKind IStringEnum<YggResourceKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator YggResourceKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
