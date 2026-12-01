// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What an SFTP account's login may do, spelled like the console's SFTP
/// accounts API (<c>upload_only</c>, <c>read_only</c>, <c>read_write</c>).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<SftpAccessSetting>))]
public readonly partial record struct SftpAccessSetting(string Value) : IStringEnum<SftpAccessSetting>
{
    /// <summary><c>upload_only</c></summary>
    public static SftpAccessSetting UploadOnly { get; } = new("upload_only");

    /// <summary><c>read_only</c></summary>
    public static SftpAccessSetting ReadOnly { get; } = new("read_only");

    /// <summary><c>read_write</c></summary>
    public static SftpAccessSetting ReadWrite { get; } = new("read_write");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "upload_only" or "read_only" or "read_write";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>upload_only</c></summary>
        public const string UploadOnly = "upload_only";

        /// <summary><c>read_only</c></summary>
        public const string ReadOnly = "read_only";

        /// <summary><c>read_write</c></summary>
        public const string ReadWrite = "read_write";
    }

    static SftpAccessSetting IStringEnum<SftpAccessSetting>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator SftpAccessSetting(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
