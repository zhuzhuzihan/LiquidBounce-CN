<script lang="ts">
    import {slide} from "svelte/transition";
    import {quintOut} from "svelte/easing";
    import {createEventDispatcher} from "svelte";
    import GenericSelect from "./GenericSelect.svelte";
    import {localizeName} from "../../../../../theme/localization";

    export let options: string[];
    export let value: string;
    export let title: string;

    function localizeOption(option: string): string {
        if (title === "服务器资源包") {
            return {
                Prompt: "询问",
                Enabled: "启用",
                Disabled: "禁用",
            }[option] ?? option;
        }

        return localizeName(option, false);
    }

    const dispatch = createEventDispatcher<{
        change: { value: string }
    }>();

    function handleOptionClick(o: string) {
        value = o;
        dispatch("change", {value: o});
    }
</script>

<!-- svelte-ignore a11y-click-events-have-key-events -->
<!-- svelte-ignore a11y-no-static-element-interactions -->
<GenericSelect closeOnInternalClick={true}>
    <span slot="title"><span class="title">{title}</span> {localizeOption(value)}</span>

    <svelte:fragment slot="options">
        {#each options as o}
            <div on:click={() => handleOptionClick(o)} class="option" class:active={o === value}
                 transition:slide|global={{ duration: 200, easing: quintOut }}>{localizeOption(o)}</div>
        {/each}
    </svelte:fragment>
</GenericSelect>

<style lang="scss">

  .title {
    font-weight: 600;
  }

  .option {
    font-weight: 500;
    color: var(--menu-text-dimmed-color);
    font-size: 20px;
    padding: 15px 20px;
    transition: ease color .2s;

    &:hover {
      color: var(--menu-text-color);
    }

    &.active {
      color: var(--accent-color);
    }
  }
</style>
