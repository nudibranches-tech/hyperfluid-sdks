// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Who chooses a database's backup target when <c>backupTarget</c> names none.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<BackupPlacement>))]
public readonly partial record struct BackupPlacement(string Value) : IStringEnum<BackupPlacement>
{
    /// <summary><c>platform</c></summary>
    public static BackupPlacement Platform { get; } = new("platform");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "platform";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>platform</c></summary>
        public const string Platform = "platform";
    }

    static BackupPlacement IStringEnum<BackupPlacement>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator BackupPlacement(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
