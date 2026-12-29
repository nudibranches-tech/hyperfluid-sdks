// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What a principal did to a virtual machine's configuration.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<VirtualMachineChangeAction>))]
public readonly partial record struct VirtualMachineChangeAction(string Value) : IStringEnum<VirtualMachineChangeAction>
{
    /// <summary><c>hardware_staged</c></summary>
    public static VirtualMachineChangeAction HardwareStaged { get; } = new("hardware_staged");

    /// <summary><c>layout_staged</c></summary>
    public static VirtualMachineChangeAction LayoutStaged { get; } = new("layout_staged");

    /// <summary><c>restart_requested</c></summary>
    public static VirtualMachineChangeAction RestartRequested { get; } = new("restart_requested");

    /// <summary><c>pending_changes_discarded</c></summary>
    public static VirtualMachineChangeAction PendingChangesDiscarded { get; } = new("pending_changes_discarded");

    /// <summary><c>root_disk_released</c></summary>
    public static VirtualMachineChangeAction RootDiskReleased { get; } = new("root_disk_released");

    /// <summary><c>desktop_channels_opted_out</c></summary>
    public static VirtualMachineChangeAction DesktopChannelsOptedOut { get; } = new("desktop_channels_opted_out");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "hardware_staged"
                or "layout_staged"
                or "restart_requested"
                or "pending_changes_discarded"
                or "root_disk_released"
                or "desktop_channels_opted_out";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>hardware_staged</c></summary>
        public const string HardwareStaged = "hardware_staged";

        /// <summary><c>layout_staged</c></summary>
        public const string LayoutStaged = "layout_staged";

        /// <summary><c>restart_requested</c></summary>
        public const string RestartRequested = "restart_requested";

        /// <summary><c>pending_changes_discarded</c></summary>
        public const string PendingChangesDiscarded = "pending_changes_discarded";

        /// <summary><c>root_disk_released</c></summary>
        public const string RootDiskReleased = "root_disk_released";

        /// <summary><c>desktop_channels_opted_out</c></summary>
        public const string DesktopChannelsOptedOut = "desktop_channels_opted_out";
    }

    static VirtualMachineChangeAction IStringEnum<VirtualMachineChangeAction>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator VirtualMachineChangeAction(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
