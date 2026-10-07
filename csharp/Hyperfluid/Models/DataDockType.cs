// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<DataDockType>))]
public readonly partial record struct DataDockType(string Value) : IStringEnum<DataDockType>
{
    /// <summary><c>trino</c></summary>
    public static DataDockType Trino { get; } = new("trino");

    /// <summary><c>object_storage</c></summary>
    public static DataDockType ObjectStorage { get; } = new("object_storage");

    /// <summary><c>s3_gateway</c></summary>
    public static DataDockType S3Gateway { get; } = new("s3_gateway");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "trino" or "object_storage" or "s3_gateway";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>trino</c></summary>
        public const string Trino = "trino";

        /// <summary><c>object_storage</c></summary>
        public const string ObjectStorage = "object_storage";

        /// <summary><c>s3_gateway</c></summary>
        public const string S3Gateway = "s3_gateway";
    }

    static DataDockType IStringEnum<DataDockType>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator DataDockType(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
