// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<DataDockStatus>))]
public readonly partial record struct DataDockStatus(string Value) : IStringEnum<DataDockStatus>
{
    /// <summary><c>Offline</c></summary>
    public static DataDockStatus Offline { get; } = new("Offline");

    /// <summary><c>Online</c></summary>
    public static DataDockStatus Online { get; } = new("Online");

    /// <summary><c>Pending</c></summary>
    public static DataDockStatus Pending { get; } = new("Pending");

    /// <summary><c>Sleeping</c></summary>
    public static DataDockStatus Sleeping { get; } = new("Sleeping");

    /// <summary><c>Deleting</c></summary>
    public static DataDockStatus Deleting { get; } = new("Deleting");

    /// <summary><c>Checking</c></summary>
    public static DataDockStatus Checking { get; } = new("Checking");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "Offline" or "Online" or "Pending" or "Sleeping" or "Deleting" or "Checking";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Offline</c></summary>
        public const string Offline = "Offline";

        /// <summary><c>Online</c></summary>
        public const string Online = "Online";

        /// <summary><c>Pending</c></summary>
        public const string Pending = "Pending";

        /// <summary><c>Sleeping</c></summary>
        public const string Sleeping = "Sleeping";

        /// <summary><c>Deleting</c></summary>
        public const string Deleting = "Deleting";

        /// <summary><c>Checking</c></summary>
        public const string Checking = "Checking";
    }

    static DataDockStatus IStringEnum<DataDockStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator DataDockStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
